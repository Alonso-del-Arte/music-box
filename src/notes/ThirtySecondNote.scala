package notes

import tuner.Pitch

class ThirtySecondNote(pitch: Pitch) extends MusicalNote(pitch) {

  // TODO: Write tests for this
  override def symbolFinaleFont: String = "Char = '?'"

  def symbolUnicode: String = "\uD834\uDD62"

}
