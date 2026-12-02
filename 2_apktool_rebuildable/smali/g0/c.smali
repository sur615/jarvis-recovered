.class public final Lg0/c;
.super Lg0/b;
.source "SourceFile"


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    .line 1
    sget-object p1, Lg0/a;->b:Lg0/a;

    invoke-direct {p0, p1}, Lg0/c;-><init>(Lg0/b;)V

    return-void
.end method

.method public constructor <init>(Lg0/b;)V
    .locals 1

    const-string v0, "initialExtras"

    invoke-static {v0, p1}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    .line 2
    invoke-direct {p0}, Lg0/b;-><init>()V

    .line 3
    iget-object v0, p0, Lg0/b;->a:Ljava/io/Serializable;

    check-cast v0, Ljava/util/LinkedHashMap;

    iget-object p1, p1, Lg0/b;->a:Ljava/io/Serializable;

    check-cast p1, Ljava/util/LinkedHashMap;

    .line 4
    invoke-interface {v0, p1}, Ljava/util/Map;->putAll(Ljava/util/Map;)V

    return-void
.end method
