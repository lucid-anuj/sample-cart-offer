package com.tests;

import com.base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.payloads.CartPayload;
import com.payloads.OfferPayload;
import com.services.CartService;
import com.services.OfferService;

import java.util.List;

@Listeners(com.base.TestListener.class)
public class CartOfferTest extends BaseTest {

    OfferService offerService = new OfferService();
    CartService cartService = new CartService();

    // TestCase_01
    @Test(description = "Flat amount offer applied successfully")
    public void verifyFlatAmountOffer() {

        offerService.addOffer(
                new OfferPayload(1, "FLATX", 10, List.of("p1"))
        ).then().statusCode(200);

        int finalAmount = cartService
                .applyOffer(new CartPayload(200, 1, 1))
                .jsonPath().getInt("cart_value");

        Assert.assertEquals(finalAmount, 190);
    }

    // TestCase_02
    @Test(description = "Flat percentage offer applied successfully")
    public void verifyFlatPercentageOffer() {

        offerService.addOffer(
                new OfferPayload(1, "FLAT_PERCENT", 10, List.of("p1"))
        ).then().statusCode(200);

        int finalAmount = cartService
                .applyOffer(new CartPayload(200, 1, 1))
                .jsonPath().getInt("cart_value");

        Assert.assertEquals(finalAmount, 180);
    }

    // TestCase_03
    @Test(description = "Offer not applied for non eligible segment")
    public void verifyOfferNotAppliedForDifferentSegment() {

        offerService.addOffer(
                new OfferPayload(1, "FLATX", 20, List.of("p1"))
        );

        int finalAmount = cartService
                .applyOffer(new CartPayload(200, 2, 1))
                .jsonPath().getInt("cart_value");

        Assert.assertEquals(finalAmount, 200);
    }

    // TestCase_04
    @Test(description = "Discount greater than cart value")
    public void verifyDiscountMoreThanCartValue() {

        offerService.addOffer(
                new OfferPayload(1, "FLATX", 500, List.of("p1"))
        );

        int finalAmount = cartService
                .applyOffer(new CartPayload(200, 1, 1))
                .jsonPath().getInt("cart_value");

        Assert.assertEquals(finalAmount, 0);
    }

    // TestCase_05
    @Test(description = "100 percent discount")
    public void verifyHundredPercentDiscount() {

        offerService.addOffer(
                new OfferPayload(1, "FLAT_PERCENT", 100, List.of("p1"))
        );

        int finalAmount = cartService
                .applyOffer(new CartPayload(200, 1, 1))
                .jsonPath().getInt("cart_value");

        Assert.assertEquals(finalAmount, 0);
    }

    // TestCase_06
    @Test(description = "Offer applicable for multiple segments")
    public void verifyOfferForMultipleSegments() {

        offerService.addOffer(
                new OfferPayload(1, "FLATX", 30, List.of("p1", "p2"))
        );

        int finalAmount = cartService
                .applyOffer(new CartPayload(200, 2, 1))
                .jsonPath().getInt("cart_value");

        Assert.assertEquals(finalAmount, 170);
    }

    // TestCase_07
    @Test(description = "Only matestcasehing segment offer should apply")
    public void verifyOnlySegmentSpecificOfferApplied() {

        offerService.addOffer(
                new OfferPayload(1, "FLATX", 10, List.of("p1"))
        );

        offerService.addOffer(
                new OfferPayload(1, "FLATX", 50, List.of("p2"))
        );

        int finalAmount = cartService
                .applyOffer(new CartPayload(200, 1, 1))
                .jsonPath().getInt("cart_value");

        Assert.assertEquals(finalAmount, 190);
    }

    // TestCase_08
    @Test(description = "No offer exists for restaurant")
    public void verifyNoOfferForRestaurant() {

        int finalAmount = cartService
                .applyOffer(new CartPayload(200, 1, 999))
                .jsonPath().getInt("cart_value");

        Assert.assertEquals(finalAmount, 200);
    }
}