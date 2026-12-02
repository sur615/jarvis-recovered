.class public final Ls2/f;
.super Lkotlin/jvm/internal/j;
.source "SourceFile"

# interfaces
.implements Lk2/a;


# instance fields
.field public final synthetic b:Ls2/h;

.field public final synthetic c:Ljava/lang/String;

.field public final synthetic d:I


# direct methods
.method public constructor <init>(Ls2/h;Ljava/lang/String;I)V
    .locals 0

    iput-object p1, p0, Ls2/f;->b:Ls2/h;

    iput-object p2, p0, Ls2/f;->c:Ljava/lang/String;

    iput p3, p0, Ls2/f;->d:I

    const/4 p1, 0x0

    invoke-direct {p0, p1}, Lkotlin/jvm/internal/j;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 3

    iget-object v0, p0, Ls2/f;->b:Ls2/h;

    const-string v1, "input"

    iget-object v2, p0, Ls2/f;->c:Ljava/lang/String;

    invoke-static {v1, v2}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    iget-object v0, v0, Ls2/h;->b:Ljava/util/regex/Pattern;

    invoke-virtual {v0, v2}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    move-result-object v0

    const-string v1, "matcher(...)"

    invoke-static {v1, v0}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    iget v1, p0, Ls2/f;->d:I

    invoke-static {v0, v1, v2}, La/a;->c(Ljava/util/regex/Matcher;ILjava/lang/CharSequence;)Ls2/e;

    move-result-object v0

    return-object v0
.end method
