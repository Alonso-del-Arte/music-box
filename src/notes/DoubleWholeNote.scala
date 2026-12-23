package notes

import metronome.EnigmaDurationUnits
import tuner.Pitch

class DoubleWholeNote(pitch: Pitch) extends MusicalNote(pitch) {

  // TODO: Write tests for this
  override def symbolFinaleFont: String = "Char = '?'"

  // TODO: Write tests for this
  def symbolUnicode: String = "('?', 'X')"

  // TODO: Write tests for this
  override def reckonEDUs: EnigmaDurationUnits = new EnigmaDurationUnits(1)

}
