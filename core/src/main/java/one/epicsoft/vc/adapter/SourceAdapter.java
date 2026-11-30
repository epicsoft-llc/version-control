package one.epicsoft.vc.adapter;

import jakarta.annotation.Nonnull;
import jakarta.annotation.Nullable;
import one.epicsoft.vc.enums.SourceType;
import one.epicsoft.vc.jpa.entity.ComponentEntity;
import one.epicsoft.vc.version.VersionCandidate;
import java.util.List;

/**
 * One way of asking an upstream source which versions exist.
 *
 * <p>An adapter reads and reports; it decides nothing. Which of the candidates
 * wins is the rule's business, so that the same rule applies to every source and
 * a new adapter cannot quietly bring its own idea of "newest".
 *
 * <p>Every adapter is defensive about the shape of what it receives: a field that
 * is missing, a payload that changed — both end as an exception and therefore as
 * an error on the check. Guessing would produce a version number nobody can trace.
 */
public interface SourceAdapter {

  @Nonnull
  SourceType sourceType();

  /**
   * Every version the source offers for this component, unfiltered and unsorted.
   *
   * @throws SourceException when the source cannot be reached or its answer cannot be read
   */
  @Nonnull
  List<VersionCandidate> fetchCandidates(@Nonnull ComponentEntity component);

  /**
   * The same for a tag pattern other than the stored one, as a preview asks for it. Only a source that filters by name
   * uses the pattern; every other one answers as above.
   */
  @Nonnull
  default List<VersionCandidate> fetchCandidates(@Nonnull final ComponentEntity component, @Nullable final String tagPattern) {
    return this.fetchCandidates(component);
  }

  /** The part of a tag pattern the source filters on; null where the source always answers with every tag. */
  @Nullable
  default String nameFilter(@Nullable final String tagPattern) {
    return null;
  }
}
