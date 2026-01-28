package snakegame.core

import scala.collection.mutable.ArrayBuffer
import snakegame.model.*
import snakegame.bridge.*
import snakegame.render.Renderer

class Game(map: GameMap, renderer: Renderer, snake: Snake) {
  private val accessiblePositions: ArrayBuffer[Position] = ArrayBuffer.empty[Position]
  private var state = GameState.Gaming(GamingState.Running)
  private var direction = Direction.Right
  //  def willCollide(changes: Changes):Boolean = {
  //    changes.nextChange.match {
  //      case Some((added, removed)) =>
  //        points.filter((point: Point)=>{
  //          point.landscape != Ground
  //        }).exists(point => added.contains(point.position))
  //      case None => false
  //    }
  //  }

  def nextFrame():Unit = {
    //    snake.move(Direction.Left)
    val targetPos = snake.nextTarget(direction)
    map.points.find(point => point.position == targetPos) match { case Some(point) => point.landscape.match {
      case Landscape.FOOD =>
        snake.moveTo(targetPos, true)
        map.flushFoodPos(snake)
        map.synFoodLandscape()
      case Landscape.Ground => snake.moveTo(targetPos, false)
      case Landscape.Obstacle =>
        state = GameState.Gaming(GamingState.Finished)
        ()
    }
    case None => state = GameState.Gaming(GamingState.Finished)
    }
  }

  def start(): Unit = {
    map.synFoodLandscape()
    renderer.renderMap(map)
    renderer.renderSnake(snake)
    renderer.refreshScreen()
  }

  def reRender():Unit = {
    if (isAlive)
      renderer.renderMap(map)
      renderer.renderSnake(snake)
    else
      renderer.renderMsg("failed, game finished");
    renderer.refreshScreen()
  }

  def acceptInput():Unit = {
    val optionableInput = renderer.readInputAsync()
    optionableInput match {
      case Some(input) => input match {
        case Input.DirectionInput(input) => if direction == (input match {
          // if the input direction is the opposite direction of current, then don't handle, because you can't go back
          case Direction.Up => Direction.Down
          case Direction.Down => Direction.Up
          case Direction.Left => Direction.Right
          case Direction.Right => Direction.Left
        }) then () else direction = input
        case Input.UIInput(input) => if input == UIControl.Quit then state = GameState.Gaming(GamingState.Finished)
      }
      case None => ()
    }
  }
  
  def runGame():Unit = {
    while (isAlive) {
      acceptInput()
      nextFrame()
      reRender()
      Thread.sleep(500)
    }
  }
  
  def toFrame(): Frame = {
    state match {
      case GameState.Gaming(gamingState) => gamingState match {
        case GamingState.Running => ???
        case GamingState.Paused => ???
        case GamingState.Finished => ???
      }
      case GameState.UIControl(uIControlState) => uIControlState match {
        case UIControlState.Menu => ???
        case UIControlState.Quit => ???
      }
    }
  }
  

  def isAlive:Boolean = state match {
    case GameState.Gaming(GamingState.Running) => true
    case _ => false
  }

  // menu => start running

  def terminate():Unit = {
    renderer.terminateGame()
  }

}