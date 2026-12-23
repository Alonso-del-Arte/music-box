package notes

import metronome.EnigmaDurationUnits
import tuner.Pitch

class ThirtySecondNote(pitch: Pitch) extends MusicalNote(pitch) {

  // TODO: Write tests for this
  override def symbolFinaleFont: String = "Char = '?'"

  override def symbolUnicode: String = "\uD834\uDD62"

  // TODO: Write tests for this
  override def reckonEDUs: EnigmaDurationUnits = new EnigmaDurationUnits(1)

}
