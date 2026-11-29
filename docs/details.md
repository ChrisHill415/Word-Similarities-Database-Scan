# Details for P7 Word Relationships, Fall 2026

**_You should have installed all software (Java, Git, VS Code) before completing this project._** You can find 
the [directions for installation here](https://coursework.cs.duke.edu/201fall26/resources-201/-/blob/main/installingSoftware.md) (including workarounds for submitting without Git if needed).

We'll be using Git and the installation of GitLab at [coursework.cs.duke.edu](https://coursework.cs.duke.edu). All code for classwork will be kept here. Git is software used for version control, and GitLab is an online repository to store code in the cloud using Git.

**[This document details the workflow](https://coursework.cs.duke.edu/201fall26/resources-201/-/blob/main/projectWorkflow.md) for downloading the starter code for the project, updating your code on coursework using Git, and ultimately submitting to Gradescope for autograding.** We recommend that you read and follow the directions carefully this first time working on a project! While coding, we recommend that you periodically (perhaps when completing a method or small section) push your changes.


# Implementing `FindSimilarities`

This is an _optional_ assignment! Complete two methods: one to read a data file of word embeddings and one to find those words that are semantically close to a given word. You must use the method headers given below since they are used both in the JUnit tests provided in the assignment you fork and clone, and also in the Gradescope Autograder.

### Reading a file

Data files will be in the same .csv (comma separated values) format with each line containing a word/String followed by some number of double values (this is a text file, you'll likely read a line as a String and call `.split(",")` on the line).  Every line will have the first string be a word, which will be followed by a fixed number, e.g., 300, of double values that represent a semantic embedding of that word.

```
happy,-5.18798828e-04,2.5828e-04,...,1.339e-04
sad, -3.1839393e-0.4, 2.833838e-04, ...,-2.9393e-04
...
```
Note the method header below has return type `void`. This method reads the file and stores information
appropriately in instance variables to enable the next method to work as specified.
```
    public void read(String fileName) throws IOException
```

#### Reading Code

You will find code to read a file using a Scanner in the `Person201Utilities` class that's been copied into this project from the P0 project, as well as in *P3:DNABenchmark.dnaFromScanner*. We ask that you use these as a model for writing your reading code rather than asking an LLM to write it. 

If you do ask an LLM, you must document the code contributions of the LLM in [this form](https://forms.cloud.microsoft/r/i8Xnk45Njb).


### Finding Semantically Similar words

The method below will use instance variables to find the embedding vector for `key` (if that
exists) and the finds the closest `n` words to `key` using cosine similarity (use the library
method in `VectorUtils.cosineSimilarity`).

You can assume that if `key` was found in the reading then there will be at least `n` words, i.e., the code will not be tested with values of `n` that are greater than the number of words read. It is possible that `key` was not in the read/training data, in which case a zero-sized array should be returned.
```
    public List<WordDouble> getSimilar(String key, int n)
```
You'll likely want/need to look at the `WordDouble` class in the project as you write `getSimilar`. If you decide to sort `WordDouble` objects
based on the `double` value 
of the field `measure` you will find it **extremely helpful** to use the `Double.compare` comparator that compares `double` values and returns an `int` value 
that all comparators must return based on comparing `double` values.

## JUnit tests

You can test your code using the JUnit tests in `TestCosine.java`, invoked from the beaker/testing icon. *These are the same tests* that will be in the Gradescope autograder.
