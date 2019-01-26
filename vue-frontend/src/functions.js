export function minutesToHM (d, vueComponent) {
  const hours = Math.floor(d / 60)
  const minutes = (d % 60)
  // TODO: handle case when minutes or hours is 0
  let key = ''
  if (hours <= 0 && minutes > 0) {
    key = 'field.movie.duration.value.m'
  } else if (hours > 0 && minutes <= 0) {
    key = 'field.movie.duration.value.h'
  } else {
    key = 'field.movie.duration.value.hm'
  }
  return vueComponent.$t(key, { hours: hours, minutes: minutes })
}
