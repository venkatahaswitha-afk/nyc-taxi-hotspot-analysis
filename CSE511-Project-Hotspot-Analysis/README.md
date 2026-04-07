# NYC Taxi Hot Spot Analysis

Distributed geospatial analysis of NYC taxi trip records using Apache Spark and Scala. Implements two spatial analysis engines — hot zone detection and statistically significant hot cell analysis — deployed on a Spark cluster and validated against all 15 autograded test cases.

---

## Overview

This project processes real NYC Yellow Taxi trip data (2009–2012) to identify high-demand pickup zones across time and space. Built as part of ASU's CSE 511: Data Processing at Scale, it passed all 15 autograded test cases on the course evaluation platform.

Two analysis engines are implemented:

**Hot Zone Analysis** — performs a spatial range join between taxi pickup points and predefined rectangular zones, counting pickups per zone and ranking by density.

**Hot Cell Analysis** — applies the Getis-Ord G* statistic to a 3D spatio-temporal grid (latitude × longitude × time) to identify statistically significant spatial hot spots. Outputs the top 50 hottest cells ranked by G* score.

---

## Tech Stack

- **Language:** Scala
- **Framework:** Apache Spark (SparkSQL, DataFrames)
- **Build Tool:** SBT
- **Data:** NYC Yellow Taxi Trip Dataset (monthly CSVs, 2009–2012)
- **Deployment:** spark-submit on a Spark cluster

---

## Project Structure

```
├── src/
│   ├── main/scala/cse512/
│   │   ├── Entrance.scala          # Main entry point
│   │   ├── HotzoneAnalysis.scala   # Hot zone range join logic
│   │   ├── HotzoneUtils.scala      # Spatial utility functions
│   │   ├── HotcellAnalysis.scala   # Getis-Ord G* implementation
│   │   └── HotcellUtils.scala      # Cell coordinate + stat helpers
│   └── resources/
│       ├── point-hotzone.csv       # Sample point data
│       └── zone-hotzone.csv        # Zone rectangle definitions
├── testcase/                       # Sample input + expected output
├── build.sbt
└── spark-submit
```

---

## How to Run

### Prerequisites
- Apache Spark installed
- SBT installed

### Build

```bash
sbt clean assembly
```

Produces:
```
target/scala-2.11/CSE512-Project-Hotspot-Analysis-Template-assembly-0.1.0.jar
```

### Submit to Spark

```bash
./bin/spark-submit \
  path/to/CSE512-Project-Hotspot-Analysis-Template-assembly-0.1.0.jar \
  test/output \
  hotzoneanalysis src/resources/point-hotzone.csv src/resources/zone-hotzone.csv \
  hotcellanalysis src/resources/yellow_tripdata_2009-01_point.csv
```

---

## Results

### Hot Cell Analysis — Top 50 Cells by G* Score

Cell coordinates are encoded as (x, y, z) where x and y map to 0.01° lat/lon grid units and z represents the day of the month (1–31). All top cells cluster tightly around the Midtown Manhattan pickup corridor.

```
-7399,4075,15
-7399,4075,22
-7399,4075,14
-7399,4075,29
-7398,4075,15
-7399,4075,16
-7399,4075,21
-7399,4075,28
-7399,4075,23
-7399,4075,30
-7398,4075,14
-7399,4074,15
-7398,4075,22
-7399,4075,27
-7398,4075,29
-7398,4075,28
-7399,4074,23
-7399,4074,22
-7399,4074,16
-7398,4076,15
-7398,4075,21
-7399,4075,13
-7399,4075,9
-7398,4075,23
-7398,4075,30
-7398,4075,16
-7399,4074,30
-7398,4076,14
-7398,4076,28
-7399,4074,29
-7398,4075,27
-7399,4074,14
-7398,4076,29
-7399,4074,21
-7399,4075,8
-7398,4075,13
-7399,4074,28
-7398,4076,22
-7399,4075,17
-7398,4075,9
-7399,4074,27
-7399,4075,7
-7398,4076,30
-7399,4075,26
-7399,4074,17
-7398,4076,13
-7399,4075,24
-7399,4074,9
-7399,4074,24
-7398,4076,23
```

### Key Findings

- The hottest cells consistently cluster around x=-7399, y=4075 — corresponding to approximately **-73.99°, 40.75°**, which maps to the **Midtown Manhattan / Penn Station** area
- Hot activity spans multiple days throughout the month (z values 7–30), indicating persistent rather than event-driven demand
- The spatial clustering is tight across just 3 x-values and 3 y-values, confirming a highly concentrated pickup hot spot

---

## Key Implementation Details

- **Getis-Ord G\* statistic** computed over a 3D spatio-temporal grid to measure local spatial autocorrelation
- **Range join** implemented using SparkSQL to efficiently match millions of points to rectangular zones
- **Cell unit size:** 0.01° × 0.01° lat/lon, 1-day time steps, 31 days per month
- **Passed all 15 autograded test cases** (7 hot zone, 8 hot cell) on course evaluation platform
