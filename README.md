HtmlAnalyzer

What is it?
A program in Java that connects to a URL, reads the HTML and returns the text 
that is nested inside the greatest number of tags.

Simple example:
If you pass a URL with this HTML:

<html>
  <body>
    <div>
      <p>
        This text is deeply nested
      </p>
    </div>
  </body>
</html>

The program returns:
This text is deeply nested


How to use?

1. Compile the code:
   javac HtmlAnalyzer.java

2. Run it by passing the URL:
   java HtmlAnalyzer "https://www.example.com"

3. The program shows the result or an error message


What can it return?

Success: The text found at maximum depth
Error: "malformed HTML" (unbalanced tags)
Error: "URL connection error" (connection problem)


How does it work internally?

The program uses a data structure called Stack to track the tags:

1. When it finds an opening tag (<div>) -> pushes to the stack
2. When it finds a closing tag (</div>) -> pops from the stack
3. When it finds text -> checks the depth (stack size)
4. Stores the text that is at maximum depth

If the stack becomes unbalanced (tag not closed), it returns an error.


Technologies used:

Java (version 11 or higher)
BufferedReader to read lines
Stack to track depth
URL to connect to the web


Test examples:

Test 1 - Simple HTML:
java HtmlAnalyzer "https://www.example.com"
Result: Some text from the page

Test 2 - Malformed HTML:
java HtmlAnalyzer "https://some-site-with-error.com"
Result: malformed HTML

Test 3 - No internet:
java HtmlAnalyzer "https://does-not-exist.com"
Result: URL connection error


Author: Tiago Rossini
Version: 1.0
