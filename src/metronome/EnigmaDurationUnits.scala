package metronome

class EnigmaDurationUnits(val count: Int) extends Ordered[EnigmaDurationUnits] {
  if (count < 0) {
    val excMsg = s"Count $count is not valid"
    throw new IllegalArgumentException(excMsg)
  }

  // TODO: Write tests for this
  override def compare(that: EnigmaDurationUnits): Int = 0

  // TODO: Write tests for this
  override def equals(obj: Any): Boolean = obj != null

  // TODO: Write tests for this
  override def hashCode(): Int = -1

  override def toString: String = {
    if (this.count == 1) "1 EDU" else s"${this.count} EDUs"
  }

}
