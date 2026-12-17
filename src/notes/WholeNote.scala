package notes

class WholeNote extends MusicalNote {

  // TODO: Write tests for this
  override def symbolFinaleFont: Char = '?'

  def symbolUnicode: (Char, Char) = ('\uD834', '\uDD5D')

}
