package notes

import tuner.Pitch

class QuadrupleWholeNote(pitch: Pitch) extends MusicalNote(pitch) {

  // TODO: Write tests for this
  override def symbolFinaleFont: String = "Char = '???'"

  // TODO: Write tests for this
  def symbolUnicode: String = "('X', '?')"

}
