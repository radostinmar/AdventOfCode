package util

import java.util.*
import kotlin.math.abs

data class Edge(val start: Point, val end: Point, val distance: Int = 1)

data class SearchResult(val distance: Int, val path: List<Point>)

data class PointWithCost(val point: Point, val cost: Int)

fun manhattan(first: Point, second: Point): Int =
    abs(first.x - second.x) + abs(first.y - second.y)

fun bfs(start: Point, goal: Point, edges: Set<Edge>): SearchResult {
    val visited = mutableSetOf<Point>()
    val previous = mutableMapOf<Point, Point>()
    val queue: Queue<Point> = LinkedList()
    queue.add(start)
    while (queue.isNotEmpty()) {
        val current = queue.poll()
        if (current in visited) continue
        visited.add(current)
        if (current == goal) {
            val path = getPath(current, previous)
            return SearchResult(path.size - 1, path)
        }
        edges.filter { (start, end) -> start == current && end !in visited }.forEach { edge ->
            previous[edge.end] = current
            queue.add(edge.end)
        }
    }
    return SearchResult(-1, emptyList())
}

fun dijkstra(start: Point, goal: Point, edges: Set<Edge>): SearchResult {
    val visited = mutableSetOf<Point>()
    val previous = mutableMapOf<Point, Point>()
    val queue = PriorityQueue(compareBy(PointWithCost::cost))
    queue.add(PointWithCost(start, 0))
    while (queue.isNotEmpty()) {
        (val point, val cost) = queue.poll()
        if (point in visited) continue
        visited.add(point)
        if (point == goal) {
            return SearchResult(cost, getPath(goal, previous))
        }
        edges.filter { (start, end) -> start == point && end !in visited }.forEach { (val end, val distance) ->
            val currentCost = queue.find { it.point == end }?.cost
            val alternative = cost + distance
            if (currentCost == null || currentCost > alternative) {
                previous[end] = point
                queue.removeIf { it.point == end }
                queue.add(PointWithCost(end, alternative))
            }
        }
    }
    return SearchResult(-1, emptyList())
}

fun aStar(start: Point, goal: Point, edges: Set<Edge>): SearchResult {
    val previous = mutableMapOf<Point, Point>()
    val distance = mutableMapOf<Point, Int>().withDefault { Int.MAX_VALUE }
    val guess = mutableMapOf<Point, Int>().withDefault { Int.MAX_VALUE }
    val nodes = mutableListOf(start)
    distance[start] = 0
    guess[start] = manhattan(start, goal)
    while (nodes.isNotEmpty()) {
        val current = nodes.minBy { guess.getValue(it) }
        nodes.remove(current)
        if (current == goal) {
            return SearchResult(distance.getValue(goal), getPath(goal, previous))
        }
        edges.filter { it.start == current }.forEach { (val end, val edgeDistance = distance) ->
            val alternative = distance.getValue(current) + edgeDistance
            if (alternative < distance.getValue(end)) {
                previous[end] = current
                distance[end] = alternative
                guess[end] = alternative + manhattan(end, goal)
                if (end !in nodes) {
                    nodes.add(end)
                }
            }
        }
    }
    return SearchResult(-1, emptyList())
}

fun getPath(point: Point, previous: Map<Point, Point>): List<Point> =
    generateSequence(point) { previous[it] }.toList()

