.class public final Li1/j;
.super Li1/n;
.source "SourceFile"


# instance fields
.field public final b:Li1/k;

.field public final c:Lo1/a;


# direct methods
.method public constructor <init>(Li1/k;Lo1/a;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Li1/j;->b:Li1/k;

    iput-object p2, p0, Li1/j;->c:Lo1/a;

    return-void
.end method


# virtual methods
.method public final b()Lo1/a;
    .locals 1

    iget-object v0, p0, Li1/j;->c:Lo1/a;

    return-object v0
.end method

.method public final c()Lb1/c;
    .locals 1

    iget-object v0, p0, Li1/j;->b:Li1/k;

    return-object v0
.end method
