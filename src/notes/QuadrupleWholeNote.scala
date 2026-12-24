package notes

import metronome.EnigmaDurationUnits
import tuner.Pitch

class QuadrupleWholeNote(pitch: Pitch) extends MusicalNote(pitch) {

  // TODO: Write tests for this
  override def symbolFinaleFont: String = "Char = '???'"

  // TODO: Write tests for this
  override def symbolUnicode: String = "('X', '?')"

  // TODO: Write tests for this
  override def countEDUs: EnigmaDurationUnits = EnigmaDurationUnits(9)

}
