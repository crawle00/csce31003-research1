Task

Do one of the projects listed as "GREEDY VS DYNAMIC".  Do NOT submit your project here.  Submit your project under your chosen project.  I will record your grade here.

  

You may do this project on your own or as a team of two.  If you work as a team, make sure you clear it with me first.



You may do a second project from this category for bonus points.  If you do, make sure you include a note indicating that you have mulitple submissions and which project is for bonus.  (Otherwise, I'll just grade one at random and be done.)  If you do all three, you're just doing too much work.  I'm not going to grade the third one.



Deliverables

Submit any code that you create along with a report.



Report format

We're getting more scientific here, so we are going to create a more scientific report.  The report should be formatted as follows:

Introduction: Describe the problem that you are attempting to solve, why it is important to solve it, and your hypothesis (what you expect the results will be).
It is perfectly fine if your results don't match up with your hypothesis. In fact, maybe that makes it more exciting.  (Plot twist!)
Methodology: Explain your experiment here.  Describe how data was gathered, what tools were used, how algorithms were implemented, etc.  You want to make it possible for your reader to reproduce your experiments.  At the very least, your discription of how you are going about the experiment should give your reader confidence that your techniques are correct and not flawed.
Results: Share your results and key findings here.  This can include text, comparisons, tables, graphs, and even raw data as appropriate.  
(If you have a lot of raw data, you might want to just put the data in an appendix and highlight interesting data in this section.)
Discussion: Explain what the results mean, compare the results to expected values or previous experiments, compare your various experimental results to each other, note the limits to the experiment (what the experiment didn't show), etc.
Conclusion: What are the main take-aways of this experiment? Where could the project go from here?

This is Option 2 for the Greedy vs Dynamic project.  You only need to do one of these projects.

NOTE:  If you choose this option, you will submit it here, but I will record your grade in the main project.



Background for this project

"0-1 Knapsack" is a classic algorithms problem described like this:



"Suppose we have a backpack (knapsack) that has a fixed weight capacity, and we want to fill it with items.  Each available item has a known weight and value.  Maximize the total value stored in the backpack."



A greedy strategy exists for the "fractional" variant of the problem, but the problem that we are looking at does not have an optimal greedy strategy.  We are going to focus on the original 0-1 problem and see how well a greedy strategy could do under different circumstances, and which circumstances get us closest to optimal.



Research Question

"How close close does a simple greedy strategy come to the optimal solution as item characteristics change?"



Possible hypotheses

These are just some possible hypotheses that you can adopt.  Or, pick your own:

Greedy performance increases when item values are strongly correlated with item weights.
Greedy performance decreases when a few heavy items have disproportionately high values.
The solution-quality gap changes as the knapsack capacity becomes more restrictive.
The runtime of a dynamic solution grows substantially faster than greedy runtime as the number of items increases.


Experimental design

You should systematically vary several variables and observe the results.  Some possible variables to experiment upon include:

Number of items: Increase the number of items while keeping other conditions comparable
Knapsack capacity: Test tight, moderate, and generous capacities relative to the total available item weight.
Value-weight relationship: Compare correlated values, independent random values, and cases with a few high-value items.
Item distributions: Compare narow vs broad weight ranges and uniform vs skewed value distributions.
Exact greedy heuristic: Compare greedy algorithm that chooses highest value-to-weight ratio vs an algorithm that chooses the highest absolute value first.


For every test, measure characteristics such as the following:

Total value from each algorithm
Optimality gap: (OPT - Greedy) / OPT x 100%.  AKA, how close to optimal did greedy get?
Runtime
Peak memory usage (if greedy has a different memory usage than dynamic)
Frequency with which greedy reaches the optimum
How solution quality changes across input classes


You should use identical conditions when testing each algorithm, and generate enough instances per condition to avoid drawing conclusions from lucky random inputs.  For example, if testing item distribution, test several different narrow weight ranges and several broad ranges to get an average of each.

 

What makes this scientific investigation?

You will need to generate many different scenarios, not merely test a few hand-picked examples.  You'll need to analyze the data to find patterns and discover why and when greedy works.  Since there is no optimal greedy strategy for this problem, you'll be looking at which greedy strategies work better under which conditions.



Grading

Your grade for this project will be based on the quality of your paper, how many interesting conclusions you are able to decisively prove from your experiments, and the thoroughness of your expermentation.  For example, if you just do a couple of small tests or just prove "Yep, a greedy solution sometimes fails" you won't get a lot of credit for this one.  