package notes

import metronome.EnigmaDurationUnits
import tuner.Pitch

class QuarterNote(pitch: Pitch) extends MusicalNote(pitch) {

  // TODO: Write tests for this
  override def symbolFinaleFont: String = "Char = '?'"

  // TODO: Write tests for this
  override def symbolUnicode: String = "\uD834\uDD5F"

  // TODO: Write tests for this
  override def reckonEDUs: EnigmaDurationUnits = new EnigmaDurationUnits(1)

}
