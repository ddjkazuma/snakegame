package snakegame.core

import snakegame.model.*
import snakegame.bridge.*
import snakegame.render.Renderer

class GameBuilder {

  private var points: Option[Array[Point]] = None

  private var buildingRendering: Option[Renderer] = None

  private var snakePosition: Option[Position] = None

  def withRectMap(width: Int, height: Int):GameBuilder = {
    if width < 5 || height < 5 then throw new IllegalArgumentException("rect map must be at least 5 x 5 size")
    val pointsArray: Array[Point] = new Array[Point](width * height)
    for {
      x <- 0 until width
      y <- 0 until height
    }{
      val index: Int = x * height + y // this needs to be tested
      pointsArray(index) = new Point(position = Position(x, y), landscape = Landscape.Ground)
    }
    points = Some(pointsArray)
    snakePosition = Some(Position(width/2, height/2))
    this
  }

  def obstacle(position: Position): GameBuilder = {
    ensuredPoints().find(point => point.position == position) match {
      case Some(point) => point.landscape = Landscape.Obstacle
      case None => ()
    }
    this
  }

  def startSnakeAt(position: Position): GameBuilder = {
    snakePosition = Some(position)
    this
  }
  def startSnakeAt(left: Int, top: Int): GameBuilder = {
    snakePosition = Some(Position(left, top))
    this
  }

  def obstacle(left: Int, top: Int): GameBuilder = {
    obstacle(Position(left, top))
  }

  def obstacles(positions:Seq[Position]):GameBuilder = {
    ensuredPoints().filter(positions.contains(_)).foreach(point => point.landscape = Landscape.Obstacle)
    this
  }

  private def ensuredPoints(): Array[Point] = {
    points match {
      case Some(points) => points
      case None => throw new RuntimeException("variable 'points' not initialized")
    }
  }

  def withRenderer(renderer: Renderer): GameBuilder = {
    buildingRendering = Some(renderer)
    this
  }

  private def ensuredRenderer():Renderer = {
    buildingRendering match {
      case Some(renderer) => renderer
      case None => throw new RuntimeException("variable 'buildingRenderer' not initialized")
    }
  }



  def build():Game = {
    val position: Position = snakePosition.getOrElse(Position(1, 1))
    val mapPoints = ensuredPoints()
    val gameMap = GameMap(ensuredPoints(), Position(6, 4))
    new Game(gameMap, ensuredRenderer(), Snake(position))
  }
}

object GameBuilder {
  def apply():GameBuilder = {
    new GameBuilder()
  }
}

