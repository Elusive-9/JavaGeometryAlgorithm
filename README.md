# _Simple Bezier curve_ **creation and visualization.**
## Blockquotes
> Coded it out of excitement, pretty simple small application. It could for sure be re-developed to handle many other functionalies and scenarios in the future. DISCLAIMER: By no means I think that's the best or most optimized code, I just did it for fun.
### Here's how it looks
![](/image/image.png)
### Key/Mouse binds
* There's a toggle button add, remove and move a point:
  * Add/Remove toggle:
    * Left mouse button to add point to the polygon.
    * Right mouse button to remove point from the polygon.
  * Move toggle:
    * You move a point by clicking right mouse button on it.
* You could use the button to zoom in or out.
### The algorithm itself
```
static Point findPointWithDeCasteljau(ArrayList<Point> points, float parameter) {
	ArrayList<Point> resultsArray = new ArrayList<>(points);
	float diffParam = 1.0f - parameter;

	while (resultsArray.size() > 1) {
		ArrayList<Point> tempArray = new ArrayList<>();
			
		for (int i = 1; i < resultsArray.size(); i++) {
			float calcX = resultsArray.get(i - 1).x * diffParam + resultsArray.get(i).x * parameter;
			float calcY = resultsArray.get(i - 1).y * diffParam + resultsArray.get(i).y * parameter;
			tempArray.add(new Point(calcX, calcY, Color.yellow));
		}

		resultsArray = tempArray;
	}
		
	return resultsArray.get(0);
}
```
