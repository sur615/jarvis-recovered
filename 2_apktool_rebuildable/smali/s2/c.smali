.class public final Ls2/c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lr2/g;


# instance fields
.field public final a:Ljava/lang/String;

.field public final b:I

.field public final c:I

.field public final d:Lkotlin/jvm/internal/j;


# direct methods
.method public constructor <init>(Ljava/lang/String;IILk2/p;)V
    .locals 1

    const-string v0, "input"

    invoke-static {v0, p1}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Ls2/c;->a:Ljava/lang/String;

    iput p2, p0, Ls2/c;->b:I

    iput p3, p0, Ls2/c;->c:I

    check-cast p4, Lkotlin/jvm/internal/j;

    iput-object p4, p0, Ls2/c;->d:Lkotlin/jvm/internal/j;

    return-void
.end method


# virtual methods
.method public final iterator()Ljava/util/Iterator;
    .locals 1

    new-instance v0, Ls2/b;

    invoke-direct {v0, p0}, Ls2/b;-><init>(Ls2/c;)V

    return-object v0
.end method
