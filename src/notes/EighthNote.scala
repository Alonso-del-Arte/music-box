package notes

import tuner.Pitch

class EighthNote(pitch: Pitch) extends MusicalNote(pitch) {

  // TODO: Write tests for this
  override def symbolFinaleFont: String = "Char = '?'"

  def symbolUnicode: String = "\uD834\uDD60"

}
