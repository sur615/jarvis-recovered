.class public final Ls2/e;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Ljava/util/regex/Matcher;

.field public final b:Ljava/lang/CharSequence;

.field public c:Ls2/d;


# direct methods
.method public constructor <init>(Ljava/util/regex/Matcher;Ljava/lang/CharSequence;)V
    .locals 1

    const-string v0, "input"

    invoke-static {v0, p2}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Ls2/e;->a:Ljava/util/regex/Matcher;

    iput-object p2, p0, Ls2/e;->b:Ljava/lang/CharSequence;

    return-void
.end method


# virtual methods
.method public final a()Ljava/util/List;
    .locals 1

    iget-object v0, p0, Ls2/e;->c:Ls2/d;

    if-nez v0, :cond_0

    new-instance v0, Ls2/d;

    invoke-direct {v0, p0}, Ls2/d;-><init>(Ls2/e;)V

    iput-object v0, p0, Ls2/e;->c:Ls2/d;

    :cond_0
    iget-object v0, p0, Ls2/e;->c:Ls2/d;

    invoke-static {v0}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    return-object v0
.end method
