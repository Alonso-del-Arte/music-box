package notes

import tuner.Pitch

class WholeNote(pitch: Pitch) extends MusicalNote(pitch) {

  // TODO: Write tests for this
  override def symbolFinaleFont: String = "Char = '?'"

  def symbolUnicode: String = "(Char, Char) = ('\uD834', '\uDD5D')"

}
