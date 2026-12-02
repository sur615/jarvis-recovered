.class public final Ln2/b;
.super Ln2/a;
.source "SourceFile"


# instance fields
.field public final d:LH2/c;


# direct methods
.method public constructor <init>()V
    .locals 2

    invoke-direct {p0}, Ln2/d;-><init>()V

    new-instance v0, LH2/c;

    const/4 v1, 0x7

    invoke-direct {v0, v1}, LH2/c;-><init>(I)V

    iput-object v0, p0, Ln2/b;->d:LH2/c;

    return-void
.end method


# virtual methods
.method public final a()Ljava/util/Random;
    .locals 2

    iget-object v0, p0, Ln2/b;->d:LH2/c;

    invoke-virtual {v0}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    move-result-object v0

    const-string v1, "get(...)"

    invoke-static {v1, v0}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    check-cast v0, Ljava/util/Random;

    return-object v0
.end method
