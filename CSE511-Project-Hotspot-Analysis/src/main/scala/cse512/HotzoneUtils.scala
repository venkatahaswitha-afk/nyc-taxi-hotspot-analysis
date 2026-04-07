package cse512

object HotzoneUtils {

  def ST_Contains(queryRectangle: String, pointString: String ): Boolean = {
    val rectangle=queryRectangle.split(',')
    val point=pointString.split(',')

    if (rectangle.length < 4 || point.length < 2) {
      return false
    }
    val r1=rectangle(0).toDouble
    val r2=rectangle(1).toDouble
    val r3=rectangle(2).toDouble
    val r4=rectangle(3).toDouble
    val p1=point(0).toDouble
    val p2=point(1).toDouble

    if(p1>=math.min(r1,r3) && p1<=math.max(r1,r3) && p2>=math.min(r2,r4)&&p2<=math.max(r2,r4)) {
      return true
    }
    return false // YOU NEED TO CHANGE THIS PART
  }
}
