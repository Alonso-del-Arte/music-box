package notes

import metronome.EnigmaDurationUnits
import tuner.Pitch

class SixtyFourthNote(pitch: Pitch) extends MusicalNote(pitch) {

  // TODO: Write tests for this
  override def symbolFinaleFont: String = "Char = '?'"

  def symbolUnicode: String = "\uD834\uDD63"

  override def countEDUs: EnigmaDurationUnits = EnigmaDurationUnits(64)

}
