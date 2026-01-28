package snakegame.bridge

import com.googlecode.lanterna.{TextCharacter, TextColor}
import com.googlecode.lanterna.graphics.TextGraphics
import com.googlecode.lanterna.input.{KeyStroke, KeyType}
import com.googlecode.lanterna.screen.TerminalScreen
import com.googlecode.lanterna.terminal.{DefaultTerminalFactory, Terminal}

import scala.collection.mutable.ListBuffer
import snakegame.core.*
import snakegame.render.*
import snakegame.model.*

class LanternaRenderer private(terminal: Terminal, screen: TerminalScreen, graphics: TextGraphics) extends Renderer {
  private val colOffset: Int = 8
  private val rowOffset: Int = 4


  override def renderMap(map: GameMap): Unit = {
    // set the textGraphicAreas according to
    map.points.foreach(point => {
      val textCharacter: TextCharacter =
        point.landscape match {
          case Landscape.Ground => TextCharacter.fromCharacter(' ', TextColor.ANSI.WHITE, TextColor.ANSI.WHITE)(0)
          case Landscape.Obstacle => TextCharacter.fromCharacter('\u2588', TextColor.ANSI.BLACK, TextColor.ANSI.WHITE)(0)
          case Landscape.FOOD => TextCharacter.fromCharacter('\u2588', TextColor.ANSI.GREEN, TextColor.ANSI.WHITE)(0)
        }

      fillPosWithTextCharacter(point.position, textCharacter)
    })



  }

  def renderSnake(snake: Snake): Unit = {
    snake.getPositions.foreach(position => {
      fillPosWithTextCharacter(position, TextCharacter.fromCharacter('\u2588', TextColor.ANSI.BLUE, TextColor.ANSI.WHITE)(0))
    })
  }

  private def fillPosWithTextCharacter(position: Position, textCharacter: TextCharacter): Unit = {
    val left = position.column * 2 + colOffset
    val top = position.row + rowOffset
    graphics.setCharacter(left, top, textCharacter)
    graphics.setCharacter(left + 1, top, textCharacter)
  }

  override def refreshScreen(): Unit = {
    screen.refresh()
  }

  private def lastKeystroke(): KeyStroke = {
    val keys: ListBuffer[KeyStroke] = ListBuffer()
    var keysLeft = true
    while (keysLeft) {
      val key = screen.pollInput()
      if (key == null)
        keysLeft = false
      else
        keys.addOne(key)
    }
    if keys.nonEmpty then keys.last else null
  }


  override def readInputAsync(): Option[Input] = {
    val key = lastKeystroke();
    if (key == null)
      None
    else key.getKeyType match {
      case KeyType.Character =>
        key.getCharacter match {
          case 'A' | 'a' => Some(Input.DirectionInput(Direction.Left))
          case 'W' | 'w' => Some(Input.DirectionInput(Direction.Up))
          case 'S' | 's' => Some(Input.DirectionInput(Direction.Down))
          case 'D' | 'd' => Some(Input.DirectionInput(Direction.Right))
          case 'Q' | 'q' => Some(Input.UIInput(UIControl.Quit))
          case _ => None
        }
      case _ => None

    }
  }

  override def renderMsg(msg: String): Unit = {
    graphics.putString(1, 0, s"terminated")
  }

  override def terminateGame(): Unit = {
    screen.stopScreen(true)
  }

}

object LanternaRenderer {
  def apply(): LanternaRenderer = {
    val terminal = new DefaultTerminalFactory().createTerminal()
    val screen = TerminalScreen(terminal)
    screen.startScreen()
    val currentTerminalSize = screen.getTerminalSize

    val graphics: TextGraphics = screen.newTextGraphics()
    new LanternaRenderer(terminal, screen, graphics)
  }
}