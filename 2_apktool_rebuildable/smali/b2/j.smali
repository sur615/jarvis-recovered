.class public final Lb2/j;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lb2/i;
.implements Ljava/io/Serializable;


# static fields
.field public static final b:Lb2/j;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lb2/j;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Lb2/j;->b:Lb2/j;

    return-void
.end method


# virtual methods
.method public final fold(Ljava/lang/Object;Lk2/p;)Ljava/lang/Object;
    .locals 0

    return-object p1
.end method

.method public final get(Lb2/h;)Lb2/g;
    .locals 1

    const-string v0, "key"

    invoke-static {v0, p1}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const/4 p1, 0x0

    return-object p1
.end method

.method public final hashCode()I
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public final minusKey(Lb2/h;)Lb2/i;
    .locals 1

    const-string v0, "key"

    invoke-static {v0, p1}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    return-object p0
.end method

.method public final plus(Lb2/i;)Lb2/i;
    .locals 1

    const-string v0, "context"

    invoke-static {v0, p1}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    return-object p1
.end method

.method public final toString()Ljava/lang/String;
    .locals 1

    const-string v0, "EmptyCoroutineContext"

    return-object v0
.end method
