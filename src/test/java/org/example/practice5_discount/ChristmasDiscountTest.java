package org.example.practice5_discount;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

/**
 * Single: amount
 * - zero
 * - positive
 *
 * Interactions;
 * - amount on christmas
 * - amount not on christmas
 *
 * output:
 * - zero
 * - positive
 *
 * 1 -> positive + C
 * 2 -> positive + !C
 * 3 -> zero + C
 * 4 -> zero + !C
 * 5 -> negative ....
 *
 */
class ChristmasDiscountTest {


}