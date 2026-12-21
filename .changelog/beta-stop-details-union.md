feat(api): return the `BetaStopDetails` union from `stopDetails()` on beta messages

Rebuild any library that was built against an earlier version and reads `stopDetails()` on a beta message, or it can throw `ClassCastException`. To read a refusal's category:

```java
message.stopDetails().flatMap(BetaStopDetails::refusal).flatMap(BetaRefusalStopDetails::category)
```
