package cs271.lab.list

/** Exercises iterator traversal, with expected values for students to complete. */
class TestIterator extends munit.FunSuite:

  test("testEmptyList"):
    val list = Fixture.fixture()
    val iterator = list.iterator
    assert(!iterator.hasNext)

  test("testNonEmptyList".tag(ExpectedFail)):
    val list = Fixture.fixture()
    Fixture.populate(list)
    val i = list.iterator

    assert(i.hasNext)
    assert(i.next() == 33)
    // TODO fix the expected values in the assertions below
    assert(i.hasNext)
    assert(i.next() == 0)
    assert(i.hasNext)
    assert(i.next() == 0)
    assert(i.hasNext)
    assert(i.next() == 0)
    assert(i.hasNext)
    assert(i.next() == 0)
    assert(i.hasNext)
    assert(i.next() == 0)
    assert(i.hasNext)
    assert(i.next() == 0)
    assert(i.hasNext)

  test("testAverageValue".tag(ExpectedFail)):
    val list = Fixture.fixture()
    Fixture.populate(list)

    val sum: Int = 0
    val n: Int = 0
    // TODO replace these placeholders and compute the average (mean) in a loop over the list
    // (defined as the sum of the items divided by the number of items)
    assert(n == 7)
    assert((sum.toDouble / n).round == 61)

end TestIterator
