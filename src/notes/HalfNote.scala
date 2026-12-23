package notes

import metronome.EnigmaDurationUnits
import tuner.Pitch

class HalfNote(pitch: Pitch) extends MusicalNote(pitch) {

  // TODO: Write tests for this
  override def symbolFinaleFont: String = "Char = '?'"

  override def symbolUnicode: String = "\uD834\uDD5E"

  // TODO: Write tests for this
  override def reckonEDUs: EnigmaDurationUnits = new EnigmaDurationUnits(1)

}
