package polaris.api.module.impl.visual.esp;

import java.util.List;
import polaris.api.module.impl.visual.esp.TagPart;

record PlayerTag(List<TagPart> voice, List<TagPart> donation, List<TagPart> prefix, List<TagPart> name, List<TagPart> suffix) {
}

