package notes

import metronome.EnigmaDurationUnits
import tuner.Pitch

class OneHundredTwentyEighthNote(pitch: Pitch) extends MusicalNote(pitch) {

  // TODO: Write tests for this
  override def symbolFinaleFont: String = "Char = '?'"

  // TODO: Write tests for this
  def symbolUnicode: String = "('?', '?')"

  // TODO: Write tests for this
  override def countEDUs: EnigmaDurationUnits = EnigmaDurationUnits(64)

}
