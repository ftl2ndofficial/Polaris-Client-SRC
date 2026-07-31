package polaris.utils.render.item;

import java.util.List;
import polaris.utils.render.item.CachedItemQuad;

record CachedItemGeometry(List<CachedItemQuad> quads, boolean animated, boolean specialRenderer) {
}

