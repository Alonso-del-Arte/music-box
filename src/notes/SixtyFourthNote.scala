package notes

import metronome.EnigmaDurationUnits
import tuner.Pitch

class SixtyFourthNote(pitch: Pitch) extends MusicalNote(pitch) {

  // TODO: Write tests for this
  override def symbolFinaleFont: String = "Char = '?'"

  // TODO: Write tests for this
  def symbolUnicode: String = "('X', 'X')"

  // TODO: Write tests for this
  override def countEDUs: EnigmaDurationUnits = EnigmaDurationUnits(8192)

}
