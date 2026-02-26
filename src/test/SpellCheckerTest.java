package test;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SpellCheckerTest {

	//A spellchecker should be able to tell us how many words it currently knows about

	@Test
	void test() {
		//1. Create the object to be tested
		SpellChecker checker = new SpellChecker();

		//2. Call the method being tested
		int words = checker.getNumberOfWords();

		//3. Use assertions to validate
		assertEquals(0, words);
	}
	//The number of words a spellchecker knows about should go up by one whenever a new word is added
	@Test
	void test(){
		SpellChecker checker = new SpellChecker(); //spellchecker object
		Word newWord = new Word ("new"); //create a new word
		checker.addWord(newWord); //add word to spellchecker
		int words = checker.getNumberOfWords(); //check how many words the spellchecker knows about
		assertEquals(1, words); //there should be one word because we added a word

	}
	//If a word is added that is already contained in the spellchecker, then the number of words contained in the spellchecker should not change
	@Test
	void test(){
		SpellChecker checker = new SpellChecker(); 
		Word newWord = new Word ("new");
		Word newWord2 = new Word ("new");
		checker.addWord(newWord);
		checker.addWord(newWord2);
		int words = checker.getNumberOfWords();
		assertEquals(1, words);
	}
	//A spellchecker should be able to accept a properly spelled word and return an indication that it is properly spelled
	@Test
	void test(){
		SpellChecker checker = new SpellChecker();
		Word newWord = new Word ("new");
		boolean correct = checker.spellRight(newWord);
		assertEquals(true, correct);

	}
	//A spellchecker should be able to accept an improperly spelled word and return an indication that it is improperly spelled
	@Test
	void test(){
		SpellChecker checker = new SpellChecker();
		Word newWord = new Word ("neww");
		boolean correct = checker.spellRight(newWord);
		assertEquals(false, correct);
	}
	//A spellchecker should ignore case when checking how words are spelled (i.e. "cat" and "CaT" are both properly spelled as long as "cat" (or "Cat" or "caT", etc.) appears in our spellchecker.
	@Test
	void test(){
		SpellChecker checker = new SpellChecker();
		Word newWord = new Word ("cat");
		boolean correct = checker.spellRight(newWord);
		assertEquals(true, correct);
		Word newWord2 = new Word ("caT");
		boolean correct2 = checker.spellRight(newWord2);
		assertEquals(true, correct2);
	}
	//A spellchecker should be able to recommend a properly spelled word for any String that it is given. 
		// In other words, if I were to input the String "bamk", the spell checker could suggest that the word 
		// "bank" is properly spelled, meaning that the word "bank" is the alphabetically closest word in the 
		// spellchecker to the given String "bamk"
	@Test
	void test(){
		SpellChecker checker = new SpellChecker();
		Word newWord = new Word ("bamk");
		String newspell = checker.suggest(newWord);
		assertEquals("bank", newWord);
	}
	//If we ask the spellchecker to suggest a properly spelled word for a String that is already properly spelled, it should simply return the original word.
	@Test
	void test(){
		SpellChecker checker = new SpellChecker();
		Word newWord = new Word ("bank");
		String newspell = checker.suggest(newWord);
		assertEquals(newWord, newspell);
	}
	//Add word to spellchecker dictionary if I add a name Mohini, it should say it is spelled right
	@Test
	void test(){
		SpellChecker checker = new SpellChecker();
		Word newWord = new Word ("Mohini");
		checker.addWordToDictionary(newWord);
		boolean correct = checker.spellRight(newWord);
		assertEquals(true, correct);
	}
	//Remove word from spellchecker dictionary
	@Test
	void test(){
		SpellChecker checker = new SpellChecker();
		Word newWord = new Word ("hello");
		checker.removeWordFromDictionary(newWord);
		boolean correct = checker.spellRight(newWord);
		assertEquals(false, correct);
	}
}
