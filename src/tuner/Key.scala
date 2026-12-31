package tuner

import java.util.Locale

class Key(val sharps: Byte, val isMajor: Boolean = true) {

  // TODO: Write tests for this
  def name(locale: Locale): String = "NOT IMPLEMENTED YET"

  // TODO: Write tests for this
  def nameASCII: String = if (this.sharps == 0) {
    if (this.isMajor) "C major" else "A minor"
  } else Math.abs(this.sharps) match {
    case 1 => "G major"
    case 2 => "D major"
    case 3 => "A major"
    case 4 => "E major"
    case 5 => "B major"
    case 6 => "F-sharp major"
    case 7 => "C-sharp major"
    case _ => "??? ????"
  }

}
