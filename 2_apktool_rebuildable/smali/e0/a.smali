.class public final Le0/a;
.super Ljava/lang/RuntimeException;
.source "SourceFile"


# instance fields
.field public final b:Ld0/t;


# direct methods
.method public constructor <init>(Ld0/t;Ljava/lang/String;)V
    .locals 1

    const-string v0, "fragment"

    invoke-static {v0, p1}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-direct {p0, p2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    iput-object p1, p0, Le0/a;->b:Ld0/t;

    return-void
.end method
