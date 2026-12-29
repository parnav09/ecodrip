package org.ecodrip.data;
import java.util.List;
import java.util.Objects;
public record EnchantmentObservation(long sequence, long recordedAtMillis, int xpSeed, int slot, int topOfferCost, int bookshelfCount, String itemId, List<String> displayedOffers) {
  public EnchantmentObservation {
    if (sequence < 0 || slot < 0 || slot > 2 || topOfferCost < 0 || bookshelfCount < 0 || bookshelfCount > 15) throw new IllegalArgumentException("Invalid observation field");
    itemId = Objects.requireNonNull(itemId, "itemId").trim();
    if (itemId.isEmpty()) throw new IllegalArgumentException("itemId blank");
    displayedOffers = List.copyOf(Objects.requireNonNull(displayedOffers, "displayedOffers"));
  }
}
