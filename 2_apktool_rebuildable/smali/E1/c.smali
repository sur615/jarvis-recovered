.class public final LE1/c;
.super Ld2/c;
.source "SourceFile"


# instance fields
.field public b:Ljava/util/List;

.field public synthetic c:Ljava/lang/Object;

.field public final synthetic d:LE1/e;

.field public e:I


# direct methods
.method public constructor <init>(LE1/e;Ld2/c;)V
    .locals 0

    iput-object p1, p0, LE1/c;->d:LE1/e;

    invoke-direct {p0, p2}, Ld2/c;-><init>(Lb2/d;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, LE1/c;->c:Ljava/lang/Object;

    iget p1, p0, LE1/c;->e:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, LE1/c;->e:I

    iget-object p1, p0, LE1/c;->d:LE1/e;

    const/4 v0, 0x0

    invoke-virtual {p1, v0, p0}, LE1/e;->e(Ljava/util/List;Ld2/c;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
