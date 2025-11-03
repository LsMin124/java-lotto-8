package lotto.util;

import lotto.constants.ErrorMessage;
import lotto.constants.LottoConstants;

public final class Validator {
    private Validator() {}

    // 입력받은 구매 금액에 대한 유효성 검사
    public static Integer validatePurchageAmount(String input) {
        int amount = parseInteger(input);
        validateAmountMinimum(amount);
        validateAmountUnit(amount);
        return amount;
    }

    // 정수인지 확인
    private static int parseInteger(String input) {
        try {
            return Integer.parseInt(input);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(ErrorMessage.INVALID_INPUT_NUMBER.getMessage());
        }
    }

    // 1000 이상인지 확인
    private static void validateAmountMinimum(int amount) {
        if (amount < LottoConstants.LOTTO_PRICE) {
            throw new IllegalArgumentException(ErrorMessage.INVALID_PURCHACE_AMOUNT_MIN.getMessage());
        }
    }

    // 1000으로 나눠떨어지는지 확인
    private static void validateAmountUnit(int amount) {
        if (amount % LottoConstants.LOTTO_PRICE != 0) {
            throw new IllegalArgumentException(ErrorMessage.INVALID_PURCHACE_AMOUNT_UNIT.getMessage());
        }
    }

    
}
