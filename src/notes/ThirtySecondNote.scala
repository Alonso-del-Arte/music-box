package notes

import tuner.Pitch

class ThirtySecondNote(pitch: Pitch) extends MusicalNote(pitch) {

  // TODO: Write tests for this
  override def symbolFinaleFont: String = "Char = '?'"

  // TODO: Write tests for this
  def symbolUnicode: String = "(Char, Char) = ('\uD834', '\uDD62')"

}
