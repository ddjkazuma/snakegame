package snakegame.event

object EventDispatcher {
  private val listeners =  scala.collection.mutable.Map[Class[? <: Event], List[Event=>Unit]]()
  def subscribe[T <: Event](cls: Class[T], f: Event => Unit): Unit = {
    listeners.updateWith(cls) {
      case Some(lst) => Some(f :: lst)
      case None => Some(List(f))
    }
  }

  def publish(event: Event):Unit = {
    listeners.get(event.getClass) match {
      case Some(lst) => lst.foreach(u => u(event))
      case None =>
    }
  }
}