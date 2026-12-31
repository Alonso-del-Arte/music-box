package tuner

import java.util.Locale

class Key(val sharps: Byte, val isMajor: Boolean = true) {

  // TODO: Write tests for this
  def name(locale: Locale): String = "NOT IMPLEMENTED YET"

  // TODO: Write tests for this
  def nameASCII: String = if (this.isMajor) "C major" else "A minor"

}
