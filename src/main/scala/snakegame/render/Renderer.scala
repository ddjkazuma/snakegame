package snakegame.render

import snakegame.core.*
import snakegame.model.*

trait Renderer {
  def renderMsg(msg: String): Unit

  def renderMap(map: GameMap): Unit

  def renderSnake(snake: Snake): Unit

  def refreshScreen(): Unit

  def readInputAsync(): Option[Input]

  def terminateGame(): Unit
}

