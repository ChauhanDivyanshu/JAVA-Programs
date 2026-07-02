function reverseWordsInSentence(sentence) {
  // Split the sentence into words
  const words = sentence.split(' ');

  // Reverse each word and store them in an array
  const reversedWords = words.map(word => reverseWord(word));

  // Join the reversed words to form the reversed sentence
  const reversedSentence = reversedWords.join(' ');

  return reversedSentence;
}

function reverseWord(word) {
  // Convert the word into an array of characters, reverse it, and join it back into a string
  return word.split('').reverse().join('');
}

// Example usage:
const inputSentence = "This is a sunny day";
const reversedSentence = reverseWordsInSentence(inputSentence);
console.log(reversedSentence);