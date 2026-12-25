package notes

import metronome.EnigmaDurationUnits
import tuner.Pitch

class DoubleWholeNote(pitch: Pitch) extends MusicalNote(pitch) {

  // TODO: Write tests for this
  override def symbolFinaleFont: String = "Char = '?'"

  def symbolUnicode: String = "\uD834\uDD5C"

  override def countEDUs: EnigmaDurationUnits = EnigmaDurationUnits(8192)

}
