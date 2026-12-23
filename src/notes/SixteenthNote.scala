package notes

import metronome.EnigmaDurationUnits
import tuner.Pitch

class SixteenthNote(pitch: Pitch) extends MusicalNote(pitch) {

  // TODO: Write tests for this
  override def symbolFinaleFont: String = "Char = '?'"

  override def symbolUnicode: String = "\uD834\uDD61"

  // TODO: Write tests for this
  override def reckonEDUs: EnigmaDurationUnits = new EnigmaDurationUnits(1)

}
