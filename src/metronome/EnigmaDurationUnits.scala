package metronome

class EnigmaDurationUnits(val count: Int) {
  if (count < 0) {
    val excMsg = s"Count $count is not valid"
    throw new IllegalArgumentException(excMsg)
  }

  // TODO: Write tests for this
  override def equals(obj: Any): Boolean = false

  // TODO: Write tests for this
  override def hashCode(): Int = -1

  override def toString: String = {
    if (this.count == 1) "1 EDU" else s"${this.count} EDUs"
  }

}
