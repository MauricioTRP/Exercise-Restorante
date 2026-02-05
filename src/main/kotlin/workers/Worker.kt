package workers

interface Worker {
    val name: String
    fun startShift()
    fun endShift()
}
