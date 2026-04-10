def max_value(capacity, weights, values):
    n = len(weights)
    if capacity == 0 or n == 0:
        return 0

    dp = [[0] * (capacity + 1) for _ in range(n + 1)]

    for i in range(1, n + 1):
        for w in range(capacity + 1):
            dp[i][w] = dp[i - 1][w]
            if weights[i - 1] <= w:
                take = values[i - 1] + dp[i - 1][w - weights[i - 1]]
                if take > dp[i][w]:
                    dp[i][w] = take

    return dp[n][capacity]


def run_tests():
    print("Test Case 1")
    print("Input:\nCapacity 10")
    result1 = max_value(10, [2, 3, 4, 5], [3, 4, 5, 6])
    print("Output:\nMax value", result1, "\n")

    print("Test Case 2")
    print("Input:\nZero capacity")
    result2 = max_value(0, [1, 2, 3], [10, 20, 30])
    print("Output:\n", result2, "\n")

    print("Test Case 3")
    print("Input:\nLarge dataset")
    import random
    random.seed(42)
    result3 = max_value(50, [random.randint(1, 15) for _ in range(20)], [random.randint(10, 100) for _ in range(20)])
    print("Output:\nOptimal result", result3, "\n")

    print("Test Case 4")
    print("Input:\nSingle item")
    print("Output:\nEither pick or skip")
    print("item fits ->", max_value(10, [5], [42]))
    print("item doesnt fit ->", max_value(3, [5], [42]))


run_tests()