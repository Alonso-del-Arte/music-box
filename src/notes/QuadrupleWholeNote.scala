package notes

import metronome.EnigmaDurationUnits
import tuner.Pitch

class QuadrupleWholeNote(pitch: Pitch) extends MusicalNote(pitch) {

  // TODO: Write tests for this
  override def symbolFinaleFont: String = "Char = '???'"

  // TODO: Write tests for this
  override def symbolUnicode: String = "???? NOT AVAILABLE ???"

  override def countEDUs: EnigmaDurationUnits = EnigmaDurationUnits(16384)

}
