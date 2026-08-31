package com.example.selector;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Generates a null-safe selector for the annotated model type.
 *
 * <p>Placing this on a class, record or interface makes {@link SelectorProcessor} generate a
 * {@code <Type>Selector} exposing one method per property. A property returns the raw (nullable)
 * value, unless its type is <em>also</em> annotated — in which case it returns that type's
 * selector, and the chain continues:
 *
 * <pre>{@code
 * @GenerateSelector public class Payment { public Party getPayee() { ... } }
 * @GenerateSelector public class Party   { public Agent getAgent() { ... } }
 * @GenerateSelector public class Agent   { public String getBic() { ... } }
 *
 * String bic = PaymentSelector.of(payment)
 *         .payee()
 *         .agent()
 *         .bic();          // null anywhere in the chain -> null, never an NPE
 * }</pre>
 *
 * <p><strong>Annotate every type you want to chain through.</strong> Each annotated type gets
 * its own selector, generated independently — there is no traversal from a root. This is the
 * whole configuration mechanism: annotated means "chain into it", unannotated means "return it
 * as a value".
 *
 * <p>Miss one and it is visible rather than silent: the property returns the raw type instead
 * of a selector, so chaining any further stops compiling.
 *
 * <p>Types you cannot annotate — JDK types, third-party types — are therefore always values,
 * which means the processor can never generate into a package you do not own.
 */
@Target(ElementType.TYPE)
@Retention(RetentionPolicy.SOURCE)
public @interface GenerateSelector {
}
