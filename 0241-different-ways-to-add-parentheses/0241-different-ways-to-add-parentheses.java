class Solution {

    HashMap<String, List<Integer>> memo = new HashMap<>();

    public List<Integer> diffWaysToCompute(String expression) {

        if (memo.containsKey(expression)) {
            return memo.get(expression);
        }

        List<Integer> result = new ArrayList<>();

        if (!expression.contains("+") && !expression.contains("-") && !expression.contains("*")) {

            result.add(Integer.parseInt(expression));
            memo.put(expression , result);
            return result;
        }

        for (int i = 0; i < expression.length(); i++) {

            char ch = expression.charAt(i);

            if (ch == '+' || ch == '-' || ch == '*') {
                List<Integer> leftResult = diffWaysToCompute(expression.substring(0, i));
                List<Integer> rightResult = diffWaysToCompute(expression.substring(i + 1));

                for (int x : leftResult) {
                    for (int y : rightResult) {
                        if (ch == '+') {
                            result.add(x + y);
                        } else if (ch == '-') {
                            result.add(x - y);
                        } else if (ch == '*') {
                            result.add(x * y);
                        }
                    }
                }
            }
        }

        memo.put(expression, result);

        return result;
    }
}