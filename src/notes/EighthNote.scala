package notes

import metronome.EnigmaDurationUnits
import tuner.Pitch

class EighthNote(pitch: Pitch) extends MusicalNote(pitch) {

  // TODO: Write tests for this
  override def symbolFinaleFont: String = "Char = '?'"

  override def symbolUnicode: String = "\uD834\uDD60"

  // TODO: Write tests for this
  override def reckonEDUs: EnigmaDurationUnits = new EnigmaDurationUnits(3)

}
