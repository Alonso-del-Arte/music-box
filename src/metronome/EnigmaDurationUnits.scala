package metronome

object EnigmaDurationUnits {

  def apply(count: Int): EnigmaDurationUnits = new EnigmaDurationUnits(count)

}

/**
 * Holds a number of Enigma Duration Units (EDUs), which is how the Finale music
 * notation program measures the duration of all notes. An unmodified quarter
 * note is 1024 EDUs. A quarter note in a triplet might be 683 EDUs.
 * @param count The number of EDUs. For example, 4096, corresponding to a whole
 *              note.
 * @throws IllegalArgumentException If `count` is negative.
 * @author Alonso del Arte
 */
class EnigmaDurationUnits(val count: Int) extends Ordered[EnigmaDurationUnits] {
  if (count < 0) {
    val excMsg = s"Count $count is not valid"
    throw new IllegalArgumentException(excMsg)
  }

  override def compare(other: EnigmaDurationUnits): Int =
    this.count.compare(other.count)

  override def equals(obj: Any): Boolean = {
    obj match {
      case units: EnigmaDurationUnits =>
        this.count == units.count
      case _ => false
    }
  }

  override def hashCode(): Int = {
    val hashHigh = this.count << 20
    val hashLow = this.count >> 12
    hashHigh + hashLow
  }

  override def toString: String = {
    if (this.count == 1) "1 EDU" else s"${this.count} EDUs"
  }

}
